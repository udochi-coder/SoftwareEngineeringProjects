class Television:
    Min_channel = 1
    Max_channel = 120
    Min_volume = 0
    Max_volume = 100

    def __init__(self):
        self.channel = 1
        self.volume = 0
        self.on = False

    def turn_on(self):
        self.on = True

    def turn_off(self):
        self.on = False

    def check_power_status(self):
        return self.on

    def set_channel(self, channel):
        if self.on and self.Min_channel <= channel <= self.Max_channel:
            self.channel = channel
        else:
            raise ValueError

    def increase_volume(self):
        if self.on and self.volume < self.Max_volume:
            self.volume += 1
        else:
            raise ValueError

    def decrease_volume(self):
        if self.on and self.volume > self.Min_volume:
            self.volume -= 1
        else:
            raise ValueError

    def mute(self):
        if self.on:
            self.volume = 0

    def unmute(self):
        if self.on:
            self.volume = 40

    def get_channel(self):
        return self.channel

    def get_volume(self):
        return self.volume

    def is_on(self):
        return self.on