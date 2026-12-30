#include <algorithm>
#include <iostream>
#include <vector>

class Solution {
public:
    int minimumSize(std::vector<int>& nums, int maxOperations) {
        int low = 1;
        int high = *std::max_element(nums.begin(), nums.end());

        while (low < high) {
            const int limit = low + (high - low) / 2;
            long long operations = 0;

            for (int balls : nums) {
                operations += (balls - 1) / limit;
                if (operations > maxOperations) {
                    break;
                }
            }

            if (operations <= maxOperations) {
                high = limit;
            } else {
                low = limit + 1;
            }
        }

        return low;
    }
};

int main() {
    int count;
    int maxOperations;
    if (!(std::cin >> count >> maxOperations) || count <= 0) {
        return 1;
    }

    std::vector<int> nums(count);
    for (int& balls : nums) {
        if (!(std::cin >> balls)) {
            return 1;
        }
    }

    std::cout << Solution().minimumSize(nums, maxOperations) << '\n';
}
