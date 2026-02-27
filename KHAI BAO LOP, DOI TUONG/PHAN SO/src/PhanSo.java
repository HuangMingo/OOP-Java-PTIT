
    public class PhanSo {
        private long a, b;
        public PhanSo(long a, long b){
            this.a = a;
            this.b = b;
        }
        public long gcd(long a, long b){
            while(b != 0){
                long c = a % b;
                a = b;
                b = c;
            }
            return a;
        }
        public long lcm(long a, long b){
            return a / gcd(a, b) * b;
        }
        public void print(){
            long c = gcd(a, b), d = lcm(a, b);

        }
    }

