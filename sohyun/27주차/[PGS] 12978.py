# https://school.programmers.co.kr/learn/courses/30/lessons/12978
# [프로그래머스] 배달 : Python
import heapq

def solution(N, road, K):
    graph = [[] for _ in range(N + 1)]
    for a, b, c in road:
        graph[a].append((b, c))
        graph[b].append((a, c))
    INF = float('inf')
    distance = [INF] * (N + 1)
    distance[1] = 0
    # (누적 시간, 현재 마을 번호)
    pq = [(0, 1)]
    
    while pq:
        current_dist, current_node = heapq.heappop(pq)
        # 이미 처리된 마을 무시
        if current_dist > distance[current_node]:
            continue 
        # 인접 마을 확인
        for next_node, cost in graph[current_node]:
            new_dist = current_dist + cost
            if new_dist < distance[next_node]:
                distance[next_node] = new_dist
                heapq.heappush(pq, (new_dist, next_node))
                
    return sum(1 for d in distance if d <= K)