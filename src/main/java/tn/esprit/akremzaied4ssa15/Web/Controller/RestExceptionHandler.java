package tn.esprit.akremzaied4ssa15.Web.Controller;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import tn.esprit.akremzaied4ssa15.Exceptions.ResourceNotFoundException;

import java.util.Arrays;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ProblemDetail handleNotFound(ResourceNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    // body JSON illisible : mauvaise valeur d'enum, texte au lieu d'un nombre, JSON mal formé...
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ProblemDetail handleBadBody(HttpMessageNotReadableException e) {
        String detail = "Body JSON invalide ou mal formé";
        if (e.getCause() instanceof InvalidFormatException ife && !ife.getPath().isEmpty()) {
            String champ = ife.getPath().get(ife.getPath().size() - 1).getFieldName();
            detail = "Valeur invalide '" + ife.getValue() + "' pour le champ '" + champ + "'";
            Class<?> type = ife.getTargetType();
            if (type != null && type.isEnum()) {
                // ex : valeurs acceptées : [CITADINE, BERLINE, SUV, UTILITAIRE]
                detail += ". Valeurs acceptées : " + Arrays.toString(type.getEnumConstants());
            }
        }
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, detail);
    }

    // paramètre d'URL du mauvais type : ex. GET /vehicules/dto -> "dto" n'est pas un Long
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ProblemDetail handleTypeMismatch(MethodArgumentTypeMismatchException e) {
        String attendu = e.getRequiredType() != null ? e.getRequiredType().getSimpleName() : "?";
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                "Valeur invalide '" + e.getValue() + "' pour le paramètre '" + e.getName()
                        + "' : type attendu " + attendu);
    }
}
