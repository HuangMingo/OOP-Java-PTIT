public class Pair<K, V> {
        private int x, y;
        public Pair(int x, int y){
            this.x = x;
            this.y = y;
        }
        public boolean nguyenTo(int x){
            for(int i = 2; i <= Math.sqrt(x); i++)
                if(x % i == 0)
                    return false;
            return x >= 2;
        }
        public boolean isPrime(){
            return nguyenTo(this.x) && nguyenTo(this.y);
        }
        public String toString(){
            return String.format("%d %d", this.x, this.y);
        }
}
