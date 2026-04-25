package lld.fooddelivery;

/**
 * Lat/lng point. For interview purposes the Haversine-on-unit-km approximation
 * is fine; planar distance would be cheaper if you need it for heavy volume.
 */
public record Location(double lat, double lng) {

    /** Great-circle distance in km. */
    public double distanceKm(Location other) {
        double earthRadiusKm = 6371.0;
        double dLat = Math.toRadians(other.lat - lat);
        double dLng = Math.toRadians(other.lng - lng);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat)) * Math.cos(Math.toRadians(other.lat))
                * Math.sin(dLng / 2) * Math.sin(dLng / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return earthRadiusKm * c;
    }
}
