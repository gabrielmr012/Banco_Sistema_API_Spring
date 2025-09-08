package com.StudyProject.Rinha_de_BackEnd.exceptions;

import org.hibernate.ObjectNotFoundException;

public class MyObjectNotFound extends ObjectNotFoundException {

    public MyObjectNotFound(String message, Integer id_object){
        super(message, id_object);
    }
    
}
