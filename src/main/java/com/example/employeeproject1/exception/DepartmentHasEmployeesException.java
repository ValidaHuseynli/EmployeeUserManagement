package com.example.employeeproject1.exception;

public class DepartmentHasEmployeesException extends RuntimeException{
    public DepartmentHasEmployeesException(String message) {
        super(message);
    }
}
