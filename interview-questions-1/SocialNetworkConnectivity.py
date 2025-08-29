# Containing n members (can repeat)
# with timestamps m,
# find the earliest timestamp where 
# every member is a friend of a friend
class UnionFind:
  __arr = []
  __logFile = []
  __N = 0
  __sizes = []
  __log = []
  __max = 1

  def __init__(self, N, log):
    self.__arr = [x for x in range(N)]
    self.__sizes = [1 for _ in range(N)]
    self.__N = N
    self.__log = log

  def getRoot(self,member):
    while self.__arr[member] != member:
      self.__arr[member] = self.__arr[self.__arr[member]]
      member = self.__arr[member]
    return member
  
  def union(self,member1, member2):
    r1 = self.getRoot(member1)
    r2 = self.getRoot(member2)
    if (r1 == r2):
      return
    elif (self.__sizes[r1] > self.__sizes[r2]):
      self.__arr[r2] = r1
      self.__sizes[r1] += self.__sizes[r2]
      self.__max = self.__sizes[r1] if self.__sizes[r1] > self.__max else self.__max
    else:
      self.__arr[r1] = r2
      self.__sizes[r2] += self.__sizes[r1]
      self.__max = self.__sizes[r1] if self.__sizes[r1] > self.__max else self.__max

  def isAllConnected(self):
    return self.__max >= self.__N

  def getAllConnectedTimestamp(self):
    for i in self.__log:
      self.union(i[0], i[1])
      if self.isAllConnected():
        return i[2]

if __name__ == '__main__':
  # log file will be in the form of an array [member1, member2, timestamp]
  log = [
    [0,1,'t1'],
    [0,3,'t2'],
    [0,5,'t3'],
    [1,2,'t4'],
    [5,2,'t5'],
    [2,4,'t6'],
    [4,1,'t7']
  ]
  N = 6
  uf = UnionFind(N, log)
  print(uf.getAllConnectedTimestamp())


