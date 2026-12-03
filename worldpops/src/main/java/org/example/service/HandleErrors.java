package org.example.service;

import java.util.Optional;
import java.util.function.Supplier;

public class HandleErrors {

    public static Optional<?> handleErrorsOrReturn(
            Supplier<Optional<?>> operation, String objectType) {

        try {
            return operation.get();

        } catch (Exception e) {
            System.err.println("Error fetching "
                    + objectType + " " + e.getMessage());

            return Optional.empty();
        }
    }
}