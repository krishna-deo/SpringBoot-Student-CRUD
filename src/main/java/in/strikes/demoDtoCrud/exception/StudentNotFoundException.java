package in.strikes.demoDtoCrud.exception;

import in.strikes.demoDtoCrud.dto.ErrorResponseDTO;

public class StudentNotFoundException extends RuntimeException{
    public StudentNotFoundException(String message) {
        super(message);
    }
}
