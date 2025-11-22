package controller;

import java.util.ArrayList;

public class Observerable implements mainCaller {

    private ArrayList<Observer> observers = new ArrayList<>();
    private int sliderValue;

    @Override
    public void setSliderValue(int value) {

        if (this.sliderValue != value) {
            this.sliderValue = value;
            setBtn(sliderValue);
        }

    }

    private void sendMessage(String mesage) {
        for (Observer observer : observers) {
            observer.setMessage(mesage);
        }
    }

    public ArrayList<Observer> getObservers() {
        return observers;
    }

    public void addWindow(Observer observers) {
        this.observers.add(observers);
    }

    public void removeWindow(Observer option) {
        this.observers.remove(option);
    }

    public void notifyObserver(String status) {
        for (Observer observer : observers) {
            observer.updateStatus(status);
        }
    }

    public void addInterface(Observer newInterface) {
        observers.add(newInterface);
    }

    private void setBtn(int sliderValue) {
    }

}
