class Solution:
    def spiralOrder(self, matrix: List[List[int]]) -> List[int]:
        left, right = 0, len(matrix[0])
        top, bottom = 0, len(matrix)
        result = []
        #for top most row
        while left<right and top< bottom:
            for i in range(left, right):
                result.append(matrix[top][i])
            top = top + 1;

            for i in range(top, bottom):
                result.append(matrix[i][right-1])
            
            right = right - 1
            
            if not (top < bottom and left<right):
                break

            for i in range(right-1, left-1, -1):
                result.append(matrix[bottom-1][i])
            
            bottom = bottom -1
            
            for i in range(bottom-1, top-1, -1):
                 result.append(matrix[i][left])
            
            left = left + 1
        
        return result


