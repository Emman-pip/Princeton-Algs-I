const UnionFind = (N) => {
	const arr = Array.from({length: N}, (_, idx) => idx);
	const sizes = Array.from({length: N}, (_) => 1);
	const canonical = Array.from({length: N}, (_, idx) => idx);

	const getRoot = (val) => {
		while (arr[val] != val) {
			arr[val] = arr[arr[val]];
			val = arr[val];
		}
		return val;
	}

	const get = (val)  => {
		if (canonical[arr[val]] !== val) {
			return undefined;
		}
		return canonical[getRoot(val)];
	}

	const getSuccessor = (val) => {
		if (canonical[arr[val]] !== val) {
			return undefined;
		}
		const root = getRoot(val + 1);
		return canonical[root];
	}

	const union = (val1, val2) => {
		const r1 = getRoot(val1);
		const r2 = getRoot(val2);

		if (r1 === r2) return;
		if (sizes[r1] > sizes[r2]) {
			arr[r2] = arr[r1];
			sizes[r1] += sizes[r2];
			canonical[r1] = canonical[r1] > canonical[r2] ? canonical[r1] : canonical[r2];
		} else {
			arr[r1] = arr[r2];
			sizes[r2] += sizes[r1];
			canonical[r2] = canonical[r1] > canonical[r2] ? canonical[r1] : canonical[r2];
		}
	}

	const remove = (val) => {
		const r1 = getRoot(val);
		if (val < N - 1) {
			union(val, val+1);
		} else {
			arr[val] = -1;
		}
	}

	const printArr = () => console.log(arr, canonical);

	return { get, getSuccessor, remove, printArr }
}

const N = 6
const uf  = UnionFind(N);
uf.remove(1);
uf.remove(2);
uf.printArr()
uf.remove(4);
for (let i = 0; i < N; i++) {
	console.log(`getSuccessor ${i}: ${uf.getSuccessor(i)}`);
}
for (let i = 0; i < N; i++) {
	console.log(`get ${i}: ${uf.get(i)}`);
}
uf.printArr()

