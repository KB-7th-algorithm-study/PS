# https://school.programmers.co.kr/learn/courses/30/lessons/389480
# [프로그래머스] 완전범죄 : Python
def solution(info, n, m):
    answer = n
    dp = [[0] * (m) for _ in range(len(info)+1)]
    for i in range(1, len(info)+1):
        x = info[i-1][0]
        y = info[i-1][1]
        
        for j in range(m):
            if j < y:
                dp[i][j] = dp[i-1][j] + x
                continue
            dp[i][j] = min(dp[i-1][j-y], dp[i-1][j]+x)
            
    answer = dp[-1][-1] if dp[-1][-1] < n else -1
    
    return answer