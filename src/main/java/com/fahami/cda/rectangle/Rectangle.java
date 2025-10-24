package com.fahami.cda.rectangle;

public class Rectangle {
    // Les propriétés 
    private Integer width;
    private Integer height;

    // Les getters et setters
    public Integer getWidth() {
        return this.width;
    }

    public void setWidth(Integer width) {
        this.width = width;
    }

    public Integer getHeight() {
        return this.height;
    }

    public void setHeight(Integer height) {
        this.height = height;
    }

    /**
     * Méthode pour calculer la surface d'un rectangle
     * @return La surface du rectangle
     */
    public int surface(){
        return this.getWidth()*this.getHeight();
    }
}
