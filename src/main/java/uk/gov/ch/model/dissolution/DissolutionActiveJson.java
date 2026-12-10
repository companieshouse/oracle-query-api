package uk.gov.ch.model.dissolution;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DissolutionActiveJson {

    @JsonProperty("is_dissolution_active")
    private boolean dissolutionActive;

    public boolean isDissolutionActive() {
        return dissolutionActive;
    }

    public void setDissolutionActive(boolean dissolutionActive) {
        this.dissolutionActive = dissolutionActive;
    }
}
