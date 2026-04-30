package edu.rit.swen352.tdd.easy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TemperatureTest {
    
    @Test
    void testConstructor() {
        Temperature temp = new Temperature(32.00, Temperature.TemperatureUnit.FAHRENHEIT);
    }

    @Test
    void testGetUnit() {
        Temperature temp = new Temperature(32.00, Temperature.TemperatureUnit.FAHRENHEIT);
        assert temp.getUnit() == Temperature.TemperatureUnit.FAHRENHEIT;
    }

    @Test
    void testGetValue() {
        Temperature temp = new Temperature(32.00, Temperature.TemperatureUnit.FAHRENHEIT);
        assert temp.getValue() == 32.00;
    }

    @Test
    void testConstructorDefaultUnit() {
        Temperature temp = new Temperature(32.00);
        assert temp.getUnit() == Temperature.TemperatureUnit.CELSIUS;
    }

    @Test
    void testConstructorBelowAbsoluteZeroCelsius() {
        assertThrows(IllegalArgumentException.class, () -> {new Temperature(-274.00, Temperature.TemperatureUnit.CELSIUS);});
    }

    @Test
    void testConstructorBelowAbsoluteZeroFahrenheit() {
        assertThrows(IllegalArgumentException.class, () -> {new Temperature(-460.00, Temperature.TemperatureUnit.FAHRENHEIT);});
    }

    @Test
    void testConstructorBelowAbsoluteZeroKelvin() {
        assertThrows(IllegalArgumentException.class, () -> {new Temperature(-1.00, Temperature.TemperatureUnit.KELVIN);});
    }

    @Test
    void testConvertToSameUnit() {
        Temperature temp = new Temperature(32.00, Temperature.TemperatureUnit.FAHRENHEIT);
        Temperature result = temp.convertTo(Temperature.TemperatureUnit.FAHRENHEIT);
        assert result.getValue() == 32.00;
        assert result.getUnit() == Temperature.TemperatureUnit.FAHRENHEIT;
    }

    @Test
    void testConvertCelsiusToFahrenheit() {
        Temperature temp = new Temperature(0.00, Temperature.TemperatureUnit.CELSIUS);
        Temperature result = temp.convertTo(Temperature.TemperatureUnit.FAHRENHEIT);
        assert result.getValue() == 32.00;
        assert result.getUnit() == Temperature.TemperatureUnit.FAHRENHEIT;
    }

    @Test
    void testConvertFahrenheitToCelsius() {
        Temperature temp = new Temperature(32.00, Temperature.TemperatureUnit.FAHRENHEIT);
        Temperature result = temp.convertTo(Temperature.TemperatureUnit.CELSIUS);
        assert result.getValue() == 0.00;
        assert result.getUnit() == Temperature.TemperatureUnit.CELSIUS;
    }

    @Test
    void testConvertCelsiusToKelvin() {
        Temperature temp = new Temperature(0.00, Temperature.TemperatureUnit.CELSIUS);
        Temperature result = temp.convertTo(Temperature.TemperatureUnit.KELVIN);
        assert result.getValue() == 273.15;
        assert result.getUnit() == Temperature.TemperatureUnit.KELVIN;
    }

    @Test
    void testCovertKelvinToCelsius() {
        Temperature temp = new Temperature(273.15, Temperature.TemperatureUnit.KELVIN);
        Temperature result = temp.convertTo(Temperature.TemperatureUnit.CELSIUS);
        assert result.getValue() == 0.00;
        assert result.getUnit() == Temperature.TemperatureUnit.CELSIUS;
    }

    @Test
    void testConvertFahrenheitToKelvin() {
        Temperature temp = new Temperature(32.00, Temperature.TemperatureUnit.FAHRENHEIT);
        Temperature result = temp.convertTo(Temperature.TemperatureUnit.KELVIN);
        assert result.getValue() == 273.15;
        assert result.getUnit() == Temperature.TemperatureUnit.KELVIN;
    }

    @Test
    void testConvertKelvinToFahrenheit() {
        Temperature temp = new Temperature(273.15, Temperature.TemperatureUnit.KELVIN);
        Temperature result = temp.convertTo(Temperature.TemperatureUnit.FAHRENHEIT);
        assert result.getValue() == 32.00;
        assert result.getUnit() == Temperature.TemperatureUnit.FAHRENHEIT;
    }

}
