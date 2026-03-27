import string 

def myAtoi(self, s):
        numbers = string.digits
        negative = False
        s = s.strip()
        if s[0] == '-':
            negative = True   
            s = s[1 :  ]
        
        ret = ''
        for x in s:
            if x in numbers:
                ret += x
            else:
                break
        
        if ret == '':
            return 0
        if negative:
            return int(ret) * -1
        else:
            return int(ret)

lofio = '1337c0d3'

print(myAtoi(lofio))