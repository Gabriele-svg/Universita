class Solution(object):
    def isValid(self, s):
        open = '{[('
        if(len(s) == 1 or s[0] in '}])'): return False
        l = list()
        for c in s:
            if c in open:
                l.append(c)
            if not len(l) == 0:
                if c == '}' and l.pop() != '{':
                    return False
                if c == ']' and l.pop() != '[':
                    return False
                if c == ')' and l.pop() != '(':
                    return False  
            else:
                return False
        if(len(l) > 0): return False    
        return True