class Solution:
    def convert(self, s: str, numRows: int) -> str:
        if numRows == 1:
            return s

        formula = 2 * (numRows -1)
        res = ""
        for i in range(numRows):
            for j in range(i , len(s) , formula):
                res+= s[j]
                if i > 0 and i < numRows - 1 and j+ formula - 2*i <len(s):
                    res += s[j+ formula - 2*i]
        return res