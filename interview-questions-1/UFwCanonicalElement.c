#include <stdlib.h>
#include <stdio.h>
int *arr;
int *sizes;
int *canonicalElement;

void initializeUF(int N) {
  // set the sizes of the arrays
  arr = malloc(sizeof(int) * N);
  sizes = malloc(sizeof(int) * N);
  canonicalElement = malloc(sizeof(int) * N);

  for (int i = 0; i < N; i++) {
    arr[i] = i;
    sizes[i] = 1;
    canonicalElement[i] = i;
  }
}

int getRoot(int val) {
  while (val != arr[val]) {
		arr[val] = arr[arr[val]];
		val = arr[val];
	}
  return val;
}

void unionOp(int val1, int val2) {
  int r1 = getRoot(val1);
  int r2 = getRoot(val2);
  
  if (r1 == r2) return;
  if (sizes[r1] > sizes[r2]) {
    arr[r2] = r1;
    sizes[r1] += sizes[r2];
    canonicalElement[r1] = (canonicalElement[r1] > canonicalElement[r2]) ? canonicalElement[r1] : canonicalElement[r2];
  } else {
    arr[r1] = r2;
    sizes[r2] += sizes[r1];
    canonicalElement[r2] = (canonicalElement[r1] > canonicalElement[r2]) ? canonicalElement[r1] : canonicalElement[r2];
  } 
}

int connected(int val1, int val2) {
  return getRoot(val1) == getRoot(val2);
}

int find(int val) {
  return canonicalElement[getRoot(val)];
}

int main() {
  int N = 5;

  initializeUF(N);

  unionOp(0,2);
  unionOp(0,3);

  printf("%d\n", find(0));

  // free memory after use
  free(arr);
  free(sizes);
  return 0;
}
