package com.pn.exception;
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String r,Long id){super(r+" not found with id: "+id);}
    public ResourceNotFoundException(String r,String f,Object v){super(r+" not found with "+f+": "+v);}
}
