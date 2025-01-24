package com.example.demo.validators;

import com.example.demo.domain.Part;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 *
 *
 *
 *
 */
public class InventoryValidator implements ConstraintValidator<ValidInventory, Part> {

    // method to ensure inventory is between min and max values
    @Override
    public boolean isValid(Part part, ConstraintValidatorContext constraintValidatorContext) {

        // if the part inventory is greater than the max...
        if (part.getInv() > part.getMaxInv()) {
            // ...display an appropriate error message and return false
            constraintValidatorContext.buildConstraintViolationWithTemplate("Error: Inventory value is too large").addConstraintViolation();
            return false;
        // else if the part inventory is less than the min...
        } else if (part.getInv() < part.getMinInv()) {
            // ...display an appropriate error message and return false
            constraintValidatorContext.buildConstraintViolationWithTemplate("Error: Inventory value is too small").addConstraintViolation();
            return false;
        }

        // if the part inventory is valid, return true
        return true;
    }
}
