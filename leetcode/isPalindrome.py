import string

def isPalindrome(s):
        s = s.lower()
        s = s.replace(" ", "")
        special = string.punctuation
        print(special)
        for character in s:
            if character in special:
                print(character + '\n')
                s = s.replace(character, "")
        print(s)
        for i in range(0,len(s)):
            if s[i] != s[len(s) - i - 1]:
                return False
        return True

s = "A man, a plan, a canal: Panama"
isPalindrome(s)