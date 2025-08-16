public class BonusMilesService {

    public int calculate(int price) {
        int bonusMileCost = 20;
        int totalBonusMiles = price / bonusMileCost;
        return totalBonusMiles;
    }
}
