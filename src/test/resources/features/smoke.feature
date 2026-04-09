Feature: Merchant orders supplies in Tillhub Shop

  Scenario: Verifies cart details for multiple products
    Given the user is on the Tillhub shop
    When the user searches for "Rollen"
    Then the user can see results list contains "Belegrollen POS Go & Unzer"
    And the user can see only 1 product in the search results for "Belegrollen POS Go & Unzer"
    
    When the user adds the following items to the cart:
      | product                    | category | quantity |
      | Belegrollen POS Go & Unzer | Shop     |        5 |
      | Lenovo Tab M               | Hardware |        1 |
      | Schulung der Tillhub Kasse | Services |        1 |
    Then the correct products are in the cart
    And the subtotal excl. tax is "472,50 €"
    And the tax is "89,78 €"
    And the total incl. tax is "562,28 €"
# When the user goes to details page for "Belegrollen" under "Shop" category
# And the user adds 5 unit(s) to cart
# Then the unit price is "34,90 €"
# And the quantity is 5
# When the user goes to details page for "Lenovo Tab M" under "Hardware" category
# And the user adds 1 unit(s) to cart
# Then the unit price is "199,00 €"
# And the quantity is 1
# When the user goes to details page for "Schulung der Tillhub Kasse" under "Services" category
# And the user adds 1 unit(s) to cart
# Then the unit price is "99,00 €"
# And the quantity is 1
# When the user opens the cart
# Then the correct products are in the cart
# And the subtotal is "472,50 €"
# And the tax is "89,78 €"
# And the total is "562,28 €"
