class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        char_list_1 = list(s)
        char_list_2 = list(t)

        char_list_1.sort()
        char_list_2.sort()

        if char_list_1 == char_list_2:
            return True
        else:
            return False