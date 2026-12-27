# https://acmicpc.net/problem/14501
# [백준] 퇴사 : Python
import sys
input = sys.stdin.readline

N = int(input())
schedule = [tuple(map(int, input().split())) for _ in range(N)]
dp = [0] * (N + 1)
for i in range(N - 1, -1, -1):
    t, p = schedule[i]
    if i + t > N:
        dp[i] = dp[i + 1]
    else:
        dp[i] = max(p + dp[i + t], dp[i + 1])

print(dp[0])