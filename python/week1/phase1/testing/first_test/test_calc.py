import unittest
import calc

class TestCalculation (unittest.TestCase):
    def test_add(self):
        result = calc.add(15, 10)
        self.assertEqual(result, 25)
        self.assertNotEqual(result, 15)

    def test_multiply(this):
        result = calc.multiply(3, 2)
        this.assertEqual(result, 6)
        this.assertNotEqual(result, 7)

    def test_floor_values(self):
        result = calc.floor(6, 4)
        self.assertEqual(result, 1)
        self.assertNotEqual(result, 1.5)

    def test_raise_to_power_three(self):
        result = calc.raise_to_power_three(3)
        self.assertEqual(result, 27)

    def test_get_remainder(self):
        result = calc.get_remainder(98, 3)
        self.assertEqual(result, 2)

    def test_sum_raise_to_power_two(self):
        result = calc.raise_sum_to_power_two(22, 24)
        self.assertEqual(result, 2116)