def topKFrequent(nums, k):
        dic  = {}
        for element in nums:
            if element not in dic:
                dic[element] = 1
            else: 
                dic[element] += 1
        i = 0
        ret = []
        while i < k:
            keyMax = 0
            max = 0
            for key in dic:
                if dic[key] > max:
                    max = dic[key]
                    keyMax = key
            ret.append(keyMax)
            dic.pop(keyMax)
            i += 1
        return ret