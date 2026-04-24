package com.pet.learn_spring.core.json;

import com.pet.learn_spring.infrastructure.model.Date;
import com.pet.learn_spring.infrastructure.model.RegistrationData;
import com.pet.learn_spring.infrastructure.model.Registrations;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.test.json.JsonContent;

import java.io.IOException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
public class JsonSliceTest {

//    @Autowired
//    JsonMapper mapper;

    @Autowired
    private JacksonTester<Registrations> jacksonTester;

    private final Registrations testRegistrations = new Registrations(
            List.of(
                    new RegistrationData(
                            new Date(2020, "January", 15), 100),
                    new RegistrationData(
                            new Date(2022, "May", 19), 300),
                    new RegistrationData(
                            new Date(2022, "September", 26), 500)
            )
    );

    @Test void check_json_as_string() throws IOException {
        JsonContent<Registrations> result = jacksonTester.write(testRegistrations);
        String JonString = result.getJson();

        List<RegistrationData> list = testRegistrations.dataList();
        list.get(2).date().year();


        assertThat(JonString).isNotEqualTo("{}");
        assertThat(JonString).contains("dataList");
        assertThat(JonString).contains("\"x\":{\"year\":2020");

    }

    @Test
    public void marshal_registrations() throws IOException {

        JsonContent<Registrations> result = jacksonTester.write(testRegistrations);

        assertThat(result).hasJsonPathArrayValue("$.dataList");
        assertThat(result).extractingJsonPathNumberValue(
                "$.dataList[1].x.year"
                ).isEqualTo(2022);

        assertThat(result).extractingJsonPathStringValue(
                "$.dataList[1].x.month"
        ).isEqualTo("May");
    }

    @Test
    public void unmarshal_registrations() throws IOException {
        String jsonString = jacksonTester.write(testRegistrations).getJson();

        Registrations registrations = jacksonTester.parse(jsonString).getObject();

        assertThat(registrations.dataList().get(1).date().year()).isEqualTo(2022);
        assertThat(registrations.dataList()).hasSize(3);
        assertThat(registrations.dataList().get(1))
                .extracting(data -> data.date().month()).isEqualTo("May");
    }
}
