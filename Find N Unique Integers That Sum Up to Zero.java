class Solution {
    public int[] sumZero(int n) {
        int[]answer=new int[n];
        int index=0;
        if(n%2==1)
        {
            answer[index]=0;
            index++;
        }
          for (int i = 1; i <= n / 2; i++) {
            answer[index++] = i;
            answer[index++] = -i;
        }
        return answer;
    }
}


---

## 💡 Approach

1. If `n` is **odd**, include `0`.  
   - Reason: Without `0`, pairs `(i, -i)` always produce an **even** count.  
   - Adding `0` ensures we can still get exactly `n` elements.

2. For every integer `i` from `1` to `n/2`:
   - Add both `i` and `-i` to the array.  
   - These pairs cancel each other, keeping the sum = `0`.

This ensures:
- **Unique elements** (since no duplicates are added).  
- **Correct length** (`n` numbers).  
- **Sum = 0** because pairs cancel each other and `0` adds nothing.

---

## 📝 Dry Run

### Case 1: `n = 5`
- Since `n` is odd → add `0` → `[0]`  
- Loop (`i = 1, 2`)  
  - Add `1, -1` → `[0, 1, -1]`  
  - Add `2, -2` → `[0, 1, -1, 2, -2]`  
✅ Output: `[0, 1, -1, 2, -2]`

### Case 2: `n = 4`
- `n` is even → skip `0`  
- Loop (`i = 1, 2`)  
  - Add `1, -1` → `[1, -1]`  
  - Add `2, -2` → `[1, -1, 2, -2]`  
✅ Output: `[1, -1, 2, -2]`

---

## ⏱ Complexity Analysis
- **Time Complexity**: `O(n)` → Loop runs `n/2` times.  
- **Space Complexity**: `O(n)` → Output vector stores exactly `n` integers.  

---

## 💻 C++ Code

```cpp
class Solution {
public:
    vector<int> sumZero(int n) {
        vector<int> answer;
        
        // If n is odd, add 0
        if (n % 2 == 1)
            answer.push_back(0);
        
        // Add pairs (i, -i)
        for (int i = 1; i <= n / 2; i++) {
            answer.push_back(i);
            answer.push_back(-i);
        }
        
        return answer;
    }
};
