// आपल्या API कडून response एकसारख्या format मध्ये पाठवण्यासाठी हा class वापरू.
package com.rahul.medicare.dto;

// प्रत्येक API response साठी common structure.
public class ApiResponse {

    // Request यशस्वी झाला का?
    private boolean success;

    // Response message.
    private String message;

    // Default constructor.
    public ApiResponse() {
    }

    // Response तयार करण्यासाठी constructor.
    public ApiResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    // Success getter.
    public boolean isSuccess() {
        return success;
    }

    // Message getter.
    public String getMessage() {
        return message;
    }

    // Success setter.
    public void setSuccess(boolean success) {
        this.success = success;
    }

    // Message setter.
    public void setMessage(String message) {
        this.message = message;
    }
}
