class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        hashMap=defaultdict(list)
        for i in strs:
            sorting=''.join(sorted(i))
            hashMap[sorting].append(i)
        return list(hashMap.values())