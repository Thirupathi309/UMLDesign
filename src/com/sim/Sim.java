package com.sim;

class Sim {
    String simNo;
    String networkType;
    String serviceProvider;

    public Sim(String simNo, String networkType, String serviceProvider) {
        this.simNo = simNo;
        this.networkType = networkType;
        this.serviceProvider = serviceProvider;
    }

    public void sumDetails() {
        System.out.println("SIM Number: " + simNo);
        System.out.println("Network Type: " + networkType);
        System.out.println("Service Provider: " + serviceProvider);
    }
}

