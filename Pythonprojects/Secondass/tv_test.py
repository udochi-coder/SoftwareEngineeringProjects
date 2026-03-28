import unittest
from tv import Television

class TestTelevision(unittest.TestCase):

    def setUp(self):
        self.tv = Television()

    def test_initial_state(self):
        self.assertFalse(self.tv.check_power_status())

    def test_that_tv_can_be_turned_on_when_it_was_off(self):
        self.tv.check_power_status()
        self.tv.turn_on()
        self.assertTrue(self.tv.check_power_status())  
    def test_that_tv_can_be_turned_off_when_it_was_on(self):
        self.tv.check_power_status()
        self.tv.turn_off()
        self.assertFalse(self.tv.check_power_status())
    def test_that_when_tv_is_on_volume_can_increase(self):
        self.tv.check_power_status()
        self.tv.turn_on()
        initial_volume = self.tv.get_volume()
        self.tv.increase_volume()
        self.assertEqual(self.tv.get_volume(), initial_volume + 1)
    def test_that_when_tv_is_on_volume_can_decrease(self):
        self.tv.check_power_status()
        self.tv.turn_on()
        self.tv.volume=10
        initial_volume = self.tv.get_volume()
        self.tv.decrease_volume()
        self.assertEqual(self.tv.get_volume(), initial_volume - 1)
    def test_that_when_tv_is_off_i_try_to_increase_volume_it_raises_value_error(self):
        self.tv.check_power_status()
        with self.assertRaises(ValueError):self.tv.increase_volume()
        self.assertEqual(self.tv.get_volume(), 0)
    def test_that_when_tv_is_off_i_try_to_set_channel_it_raises_value_error(self):    
        self.tv.check_power_status()
        with self.assertRaises(ValueError):self.tv.set_channel(9)
        self.assertEqual(self.tv.get_channel(), 1)
    def test_that_if_tv_is_on_i_cant_set_above_max_channel_it_raises_value_error(self):
        self.tv.check_power_status()
        self.tv.turn_on()
        with self.assertRaises(ValueError):self.tv.set_channel(121)
        self.assertEqual(self.tv.get_channel(), 1) 
    def test_that_if_tv_is_on_i_cant_set_below_min_channel_it_raises_value_error(self):
        self.tv.check_power_status()    
        self.tv.turn_on()
        with self.assertRaises(ValueError):self.tv.set_channel(0)
        self.assertEqual(self.tv.get_channel(), 1)
    def test_that_if_tv_is_on_i_cant_reduce_below_min_volume_it_raises_value_error(self): 
        self.tv.check_power_status()
        self.tv.turn_on()
        with self.assertRaises(ValueError):self.tv.decrease_volume()
        self.assertEqual(self.tv.get_volume(), 0)
    def test_that_if_tv_is_on_i_cant_increase_above_max_volume_it_raises_value_error(self):
        self.tv.check_power_status()
        self.tv.turn_on()
        self.tv.volume=100
        with self.assertRaises(ValueError):self.tv.increase_volume()
        self.assertEqual(self.tv.get_volume(), 100)

        



if __name__ == "__main__":
    unittest.main()