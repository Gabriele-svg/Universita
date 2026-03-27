import random
import string

def generate_password(min_lenght = 8, max_lenght = 32, include_upper = True,
                      include_numbers = True, include_special = True):
    lower_case_letters = string.ascii_lowercase
    upper_case_letters = string.ascii_uppercase
    numbers = string.digits
    special = string.punctuation

    passwd = ''
    valid_passwd = False
    has_upper = False
    has_numbers = False
    has_special = False

    characters = lower_case_letters

    if include_upper:
        characters += upper_case_letters
    if include_numbers:
        characters += numbers
    if include_special:
        characters+= special

    while not valid_passwd or (len(passwd) < min_lenght and len(passwd) < max_lenght):
        new_char = random.choice(characters)
        passwd += new_char

        if include_upper and new_char in upper_case_letters:
            has_upper = True

        if include_numbers and new_char in numbers:
            has_numbers = True
        
        if include_special and new_char in special:
            has_special = True
        
        valid_passwd = True #absurdly setting the value to true and try to deny it
        if include_upper:
            valid_passwd = has_upper
        if include_numbers:
            valid_passwd = valid_passwd and has_numbers
        if include_special:
            valid_passwd = valid_passwd and has_special
        
        if len(passwd) == 32 and (not has_numbers or not has_special or not has_upper):
            passwd = ''

    return passwd


min_lenght = int(input("What's the minimum lenght of the password\n"))
max_lenght = int(input("What's the max lenght of the password\n"))
print('For the next 3 question type 1 if: Yes, type 0 if: No')
upper = bool(input('Must your password include upper case letter?\n'))
numbers = bool(input('Does it need any numbers?\n'))
special = bool(input('Any special character?\n'))
username = input('Tell me your username\n')
service = input('Tell me also the name of the service where you are using these username and password\n')
username = username.strip()
username = username.capitalize()
service = service.strip()
service = service.capitalize()

password = generate_password(min_lenght, max_lenght, upper, numbers, special)

print(f'Service = {service} Username = {username} Password = {password}')
want_to_save = bool(input("1 if you want to save the credentials on a file, 0 if you don't "))

if want_to_save:
    with open('username+password.txt', 'w') as file:
        file.write(f'Service = {service}\nUsername = {username}\nPassword = {password}\n\n')
