class Solution {
    public int flipLights(int n, int presses) {
        if (presses == 0) {
            return 1;
        }

        if (n == 1) {
            return 2;
        }

        if (n == 2) {
            return presses == 1 ? 3 : 4;
        }

        if (presses == 1) {
            return 4;
        }

        if (presses == 2) {
            return 7;
        }

        return 8;
    }
}

/*
    n = 3  pr = 1  Original state = [1, 1, 1]
    [0, 0, 0] => press 1
    [0, 0, 1] =>Can't achieve since we cannot achive this state bcz can do only one press for [1,1,1]
    [0, 1, 0] => press 3
    [0, 1, 1] => press 4
    [1, 0, 0] => can't
    [1, 0, 1] => press 2
    [1, 1, 0] => no
    [1, 1, 1] => Since we should press atleast presses button, so we should try this state also which is not possible.

    Total possible states are = 4

    n = 3   pr = 2  Original = [1, 1, 1]

    [0, 0, 0] => press 1
    [0, 0, 1] => We can get this with two presses, like change second to 0 by pressing button 2 and then press button 4 to change 1st bulb 1 to 0, so now state is [0, 0, 1] which is required, so 
        press 2 ->[1, 0, 1] press 4 => [0, 0, 1]
    [0, 1, 0] => press 3
    [0, 1, 1] => press 4
    [1, 0, 0] => press 4 => [0, 1, 1], press 1 => [1, 0, 0]
    [1, 0, 1] => press 2
    [1, 1, 0] => press 3 => [0, 1, 0], press 4 => [1, 1, 0]
    [1, 1, 1] => press 2 => [1, 0, 1], press 2 => [1, 1, 1]

    Means all 8 are possible when presses is 2
*/