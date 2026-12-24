class Solution:
    def deckRevealedIncreasing(self, deck: list[int]) -> list[int]:
        deck.sort()
        ans = [0] * len(deck)
        q = deque(range(len(deck)))
        i = 0
        for n in deck:
            i = q.popleft()
            ans[i] = n
            if q:
                q.append(q.popleft())
        return ans

        