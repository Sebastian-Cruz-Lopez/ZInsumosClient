
package com.example.ZInsumosClient.ML;

import java.util.List;


public class Result<T> {
    
    public boolean correct;
    public String erroMessage;
    public Exception ex;
    public T object;
    public List<T> objects;

    public List<T> getObjects() {
        return objects;
    }

    public void setObjects(List<T> objects) {
        this.objects = objects;
    }

}
