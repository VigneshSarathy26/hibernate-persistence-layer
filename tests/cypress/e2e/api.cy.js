describe('Ecommerce API E2E Tests', () => {
  const productId = 1;

  it('should fetch all products', () => {
    cy.request('/api/products')
      .then((response) => {
        expect(response.status).to.eq(200);
        expect(response.body).to.be.an('array');
      });
  });

  it('should add a review to a product', () => {
    const review = {
      customerEmail: 'test@example.com',
      comment: 'Excellent persistence layer!',
      rating: 5
    };

    cy.request('POST', `/api/products/${productId}/reviews`, review)
      .then((response) => {
        expect(response.status).to.eq(200);
      });

    // Verify review is added
    cy.request('/api/products')
      .then((response) => {
        const product = response.body.find(p => p.id === productId);
        expect(product).to.exist;
        expect(product.reviews).to.have.length.at.least(1);
        expect(product.reviews[product.reviews.length - 1].comment).to.eq(review.comment);
      });
  });
});
