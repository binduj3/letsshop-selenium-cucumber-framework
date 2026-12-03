package io.github.binduj3.letsshop.steps;

import io.cucumber.java.DataTableType;
import io.github.binduj3.letsshop.models.RegistrationData;

import java.util.Map;

public class DataTableTypes {
    @DataTableType
    public RegistrationData registrationData(Map<String, String> row) {
        return new RegistrationData(row.get("firstName"), row.get("lastName"), row.get("phone"),
                row.get("occupation"), row.get("gender"), row.get("password"));
    }
}