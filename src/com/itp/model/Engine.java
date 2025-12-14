package com.itp.model;


public class Engine {
	private int engineCC;
	private int engineLtr;
	private String engineType;
    private String engineMfg;
    
    public Engine() {}
    
	public Engine(int engineCC, int engineLtr, String engineType, String engineMfg) {
		super();
		this.engineCC = engineCC;
		this.engineLtr = engineLtr;
		this.engineType = engineType;
		this.engineMfg = engineMfg;
	}
	@Override
	public String toString() {
		return "Engine [engineCC=" + engineCC + ", engineLtr=" + engineLtr + ", engineType=" + engineType
				+ ", engineMfg=" + engineMfg + "]";
	}
	public int getEngineCC() {
		return engineCC;
	}
	public void setEngineCC(int engineCC) {
		this.engineCC = engineCC;
	}
	public int getEngineLtr() {
		return engineLtr;
	}
	public void setEngineLtr(int engineLtr) {
		this.engineLtr = engineLtr;
	}
	public String getEngineType() {
		return engineType;
	}
	public void setEngineType(String engineType) {
		this.engineType = engineType;
	}
	public String getEngineMfg() {
		return engineMfg;
	}
	public void setEngineMfg(String engineMfg) {
		this.engineMfg = engineMfg;
	}
    
    
}
