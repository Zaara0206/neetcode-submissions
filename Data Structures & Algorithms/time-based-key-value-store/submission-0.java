
class TimeMap {

    HashMap<String, TreeMap<Integer, String>> map;

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {

        map.putIfAbsent(key, new TreeMap<>());

        map.get(key).put(timestamp, value);
    }

    public String get(String key, int timestamp) {

        if (!map.containsKey(key)) {
            return "";
        }

        TreeMap<Integer, String> timeMap = map.get(key);

        Integer floor = timeMap.floorKey(timestamp);

        if (floor == null) {
            return "";
        }

        return timeMap.get(floor);
    }
}
