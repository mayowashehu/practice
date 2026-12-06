import unittest
import AtmProject

class TestAtmProject (unittest.TestCase):
    def setUp(self):
        AtmProject.transactions.clear()
        AtmProject.balance = 0
        AtmProject.pin="0000"

    def test_create_user_pin(self):
            result = AtmProject.create_user_pin("0000")
            self.assertFalse(result)
            result = AtmProject.create_user_pin("123")
            self.assertFalse(result)
            result = AtmProject.create_user_pin('1234')
            self.assertTrue(result)
            
    def test_get_user_pin(self):
        AtmProject.create_user_pin("1234")
        result = AtmProject.get_user_pin()
        self.assertEqual(result, "1234")
        result = AtmProject.get_user_pin()
        self.assertNotEqual(result, "0000")

    def test_deposit(self):
         result = AtmProject.deposit(0)
         self.assertFalse(result)
         result = AtmProject.deposit(-100)
         self.assertFalse(result)
         result = AtmProject.deposit(1200)
         self.assertTrue(result)
         result = AtmProject.check_balance()
         self.assertEqual(result, 1200)
         result = AtmProject.deposit(100.30)
         self.assertTrue(result)
         result = AtmProject.check_balance()
         self.assertEqual(result, 1300.30) 

    def test_withdraw(self):
         result = AtmProject.withdraw(500000)
         self.assertFalse(result)
         AtmProject.deposit(1300.30)
         result = AtmProject.check_balance()
         self.assertEqual(result, 1300.30)

         result = AtmProject.withdraw(0)
         self.assertFalse(result)
         result = AtmProject.check_balance()
         self.assertEqual(result, 1300.30)

         result = AtmProject.withdraw(-100)
         self.assertFalse(result)
         result = AtmProject.check_balance()
         self.assertEqual(result, 1300.30)

         result=AtmProject.withdraw(100)
         self.assertTrue(result)
         result =AtmProject.check_balance()
         self.assertEqual(result, 1200.30)

         AtmProject.withdraw(1200.30)
         result = AtmProject.check_balance()
         self.assertEqual(result, 0)

         AtmProject.withdraw(120)
         result = AtmProject.check_balance()
         self.assertEqual(result, 0)

    def test_get_transactions_based_on_threshold_amount(self):
         AtmProject.deposit(2000)
         AtmProject.deposit(500000)
         AtmProject.deposit(50)
         AtmProject.deposit(1000)
         AtmProject.deposit(1500)
         AtmProject.withdraw(60)
         AtmProject.withdraw(70000000)
         AtmProject.withdraw(5000)
         AtmProject.withdraw(500)
         expectedResult = [
              ['deposit', 2000, 2000],
              ['deposit', 500000, 502000],
              ['withdraw', -5000, 499490]
         ]
         actualResult = AtmProject.get_transactions_based_on_threshold_amount(2000)
         self.assertEqual(expectedResult, actualResult)
         