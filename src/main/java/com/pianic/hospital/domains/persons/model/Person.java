package com.pianic.hospital.domains.persons.model;

import java.util.Objects;

import com.pianic.hospital.shared.ids.Id;

import java.time.LocalDate;

public abstract class Person<T extends Id> {

    private final T id;

    private final String firstName; // non null, non vuoto
    private final String lastName; // non null, non vuoto

    private final LocalDate birthDate; // non null, non futura

    private final LocalDate createdAt = LocalDate.now();
    private LocalDate updatedAt;

    // Constructor

    public Person(T id, String firstName, String lastName, LocalDate birthDate) {
        validate(firstName, lastName, birthDate);
        
        this.id = id;

        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;

        this.updatedAt = this.createdAt;
    }

    // Validation

    private void validate(String firstName, String lastName, LocalDate birthDate) {
        Objects.requireNonNull(firstName, "Il nome non può essere null");
        Objects.requireNonNull(lastName, "Il cognome non può essere null");
        Objects.requireNonNull(birthDate, "La data di nascita non può essere null");

        if (firstName.isBlank()) {
            throw new IllegalArgumentException("Il nome non può essere vuoto");
        }
        if (lastName.isBlank()) {
            throw new IllegalArgumentException("Il cognome non può essere vuoto");
        }
        if (birthDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La data di nascita non può essere futura");
        }
    }

    // Getters

    public T getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public LocalDate getUpdatedAt() {
        return updatedAt;
    }

    // Utilities

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person<?> other = (Person<?>) obj;
        return Objects.equals(getId(), other.getId());
    }
}
