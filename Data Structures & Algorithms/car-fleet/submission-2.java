class Solution {
    record Car(int position, int speed) {}

    public int carFleet(int target, int[] position, int[] speed) {
        if (position.length == 1) return 1;
        int size = speed.length;
        Car[] cars = new Car[size];
        for (int i = 0; i < size; i++) {
            cars[i] = new Car(position[i], speed[i]);
        }
        Arrays.sort(cars, Comparator.comparingInt(a -> a.position));

        Deque<Car> stack = new ArrayDeque<>();
        stack.push(cars[size - 1]);

        for (int i = size - 2; i >= 0; i--) {
            Car car = cars[i];
            double t = (double)(target - car.position) / car.speed;
            Car fleet = stack.peek();
            double tf = (double)(target - fleet.position + 0.0) / (fleet.speed);

            if (tf >= t) {
                //do nothing, car will join the fleet
            } else {
                //push another car to fleet
                stack.push(car);
            }
            
        }
        return stack.size();
    }
}
