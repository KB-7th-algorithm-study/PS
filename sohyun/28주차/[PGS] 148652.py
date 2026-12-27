# https://school.programmers.co.kr/learn/courses/30/lessons/148652?language=python3
# [프로그래머스] 유사 칸토어 비트열 : Python
def solution(n, l, r):
    answer = 0  
    for i in range(l-1, r):
        if(cantor(i)):
            answer += 1
    return answer

def cantor(i):
    if(i % 5 == 2):
        return 0
    if(i < 5):
        return 1
    return cantor(i // 5)