/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package common;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HPC
 */
public class ServiceResult<T> {
    private boolean success;
    private String message;
    private T data;
    private List<String> errors;

    public ServiceResult() {
        this.errors = new ArrayList<>();
    }

    public ServiceResult(boolean success, String message, T data, List<String> errors) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.errors = errors != null ? errors : new ArrayList<>();
    }

    public static <T> ServiceResult<T> success(T data) {
        return new ServiceResult<>(true, "Success", data, null);
    }

    public static <T> ServiceResult<T> success(String message, T data) {
        return new ServiceResult<>(true, message, data, null);
    }

    public static <T> ServiceResult<T> fail(String message) {
        return new ServiceResult<>(false, message, null, null);
    }

    public static <T> ServiceResult<T> fail(String message, List<String> errors) {
        return new ServiceResult<>(false, message, null, errors);
    }

    public static <T> ServiceResult<T> fail(String message, String error) {
        List<String> errors = new ArrayList<>();
        errors.add(error);
        return new ServiceResult<>(false, message, null, errors);
    }

    public boolean isSuccess() {
        return success;
    }

    public boolean isFailed() {
        return !success;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }

    public List<String> getErrors() {
        return errors;
    }
}
