class Solution:
    def plusOne(self, digits: List[int]) -> List[int]:
        res = []
        number =0
        for i in digits:
            number = number * 10 + i

        number = number +1
        while number>0:
            res.append(number%10)
            number = number //10
        
        return list(reversed(res))
      