describe('Pruebas de Flujo en SauceDemo', () => {

  it('Debería cargar la página y permitir el login', () => {
    // En lugar de driver.get()
    cy.visit('https://www.saucedemo.com/');

    // En lugar de find_element(By.NAME, "q")
    // Usamos selectores CSS que son más potentes
    cy.get('[data-test="username"]').type('standard_user');
    cy.get('[data-test="password"]').type('secret_sauce');
    cy.get('[data-test="login-button"]').click();

    // Verificación: ¿Llegamos al inventario?
    cy.url().should('include', '/inventory.html');
    
    // Verificación de contenido
    cy.get('.inventory_item').should('have.length.at.least', 1);
  });
});