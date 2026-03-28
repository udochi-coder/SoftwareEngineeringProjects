def converter(cardnumber):
    card_str = str(cardnumber)
    new_array = []

    for ch in card_str:
        new_array.append(int(ch))

    return new_array


def Doublenumber(cardnumber):
    length = len(cardnumber)
    total = 0

    
    for number in range(length - 2, -1, -2):
        multiplication= cardnumber[number] * 2
        if multiplication > 9:
            multiplication -= 9
        total += multiplication

    return total


def Oddnumber(cardnumber):
    total = 0
    for number in range(len(cardnumber) - 1, -1, -2):
        total += cardnumber[number]

    return total


def Sum(cardnumber):
    return Doublenumber(cardnumber) + Oddnumber(cardnumber)


def Checknumber(cardnumber):
    if cardnumber[0] == 4:
        return "Visa Cards"
    elif cardnumber[0] == 5:
        return "Master Card"
    elif cardnumber[0] == 6:
        return "Discover Card"
    elif cardnumber[0] == 3 and cardnumber[1] == 7:
        return "American Express Cards"
    else:
        return "Invalid card"


def Checkstatus(cardnumber):
    array = converter(cardnumber)
    total = Sum(array)

    return "Valid" if total % 10 == 0 else "Invalid"



card = int(input("Hello, Enter card details to verify: "))

newconvert = converter(card)
checknumbers = Checknumber(newconvert)
checkstatus = Checkstatus(card)

print("Credit Card Type =", checknumbers)
print("Credit Card Number =", card)
print("Credit Digit Length =", len(newconvert))
print("Credit Card Validity Status =", checkstatus)


