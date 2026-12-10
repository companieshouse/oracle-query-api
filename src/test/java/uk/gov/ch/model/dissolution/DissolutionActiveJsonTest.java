package uk.gov.ch.model.dissolution;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

class DissolutionActiveJsonTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void defaultsToNotActive() {
        assertThat(new DissolutionActiveJson().isDissolutionActive()).isFalse();
    }

    @Test
    void getterAndSetter() {
        DissolutionActiveJson json = new DissolutionActiveJson();
        json.setDissolutionActive(true);

        assertThat(json.isDissolutionActive()).isTrue();
    }

    @Test
    void serializesToExpectedJsonStructure() {
        DissolutionActiveJson json = new DissolutionActiveJson();
        json.setDissolutionActive(true);

        JsonNode node = objectMapper.valueToTree(json);

        assertThat(node.size()).isEqualTo(1);
        assertThat(node.get("is_dissolution_active").asBoolean()).isTrue();
    }
}
