package edu.rit.swen352.tdd.easy;

public class Temperature {

  public enum TemperatureUnit {
    CELSIUS, FAHRENHEIT, KELVIN;
  }

  private static final double ABSOLUTE_ZERO_CELSIUS = -273.15;
  private static final double ABSOLUTE_ZERO_FAHRENHEIT = -459.67;
  private static final double ABSOLUTE_ZERO_KELVIN = 0.00;
  private double value;
  private TemperatureUnit unit;

  public Temperature(double value, TemperatureUnit unit) {
    if (unit == TemperatureUnit.CELSIUS && value < ABSOLUTE_ZERO_CELSIUS) {
      throw new IllegalArgumentException("Temperature cannot be below absolute zero in Celsius");
    }
    if (unit == TemperatureUnit.FAHRENHEIT && value < ABSOLUTE_ZERO_FAHRENHEIT) {
      throw new IllegalArgumentException("Temperature cannot be below absolute zero in Fahrenheit");
    }
    if (unit == TemperatureUnit.KELVIN && value < ABSOLUTE_ZERO_KELVIN) {
      throw new IllegalArgumentException("Temperature cannot be below absolute zero in Kelvin");
    }
    this.value = value;
    this.unit = unit;
  }

  public Temperature(double value) {
    this(value, TemperatureUnit.CELSIUS);
  }

  public double getValue() {
    return value;
  }

  public TemperatureUnit getUnit() {
    return unit;
  }

  public Temperature convertTo(TemperatureUnit targetUnit) {
    if (this.unit == targetUnit) {
      return new Temperature(this.value, targetUnit);
    }
    if (this.unit == TemperatureUnit.CELSIUS && targetUnit == TemperatureUnit.FAHRENHEIT) {
      return new Temperature(this.value * 9.00 / 5.00 + 32.00, targetUnit);
    }
    if (this.unit == TemperatureUnit.FAHRENHEIT && targetUnit == TemperatureUnit.CELSIUS) {
      return new Temperature((this.value - 32.00) * 5.00 / 9.00, targetUnit);
    }
    if (this.unit == TemperatureUnit.CELSIUS && targetUnit == TemperatureUnit.KELVIN) {
      return new Temperature(this.value + 273.15, targetUnit);
    }
    if (this.unit == TemperatureUnit.KELVIN && targetUnit == TemperatureUnit.CELSIUS) {
      return new Temperature(this.value - 273.15, targetUnit);
    }
    if (this.unit == TemperatureUnit.FAHRENHEIT && targetUnit == TemperatureUnit.KELVIN) {
      return new Temperature((this.value - 32.00) * 5.00 / 9.00 + 273.15, targetUnit);
    }
    if (this.unit == TemperatureUnit.KELVIN && targetUnit == TemperatureUnit.FAHRENHEIT) {
      return new Temperature((this.value - 273.15) * 9.00 / 5.00 + 32.00, targetUnit);
    }
    return null;
  }

}
