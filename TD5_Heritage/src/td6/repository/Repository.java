package td6.repository;

/**
 * Interface générique représentant un dépôt de données.
 * @param <T>  type de l'entité gérée
 * @param <ID> type de l'identifiant
 */
public interface Repository<T,ID> {
	
    /**
     * Retourne l'entité correspondant à l'identifiant donné.
     *
     * Préconditions :
     *  - id ne doit pas être null
     *
     * Postconditions :
     *  - Retourne l'entité correspondante si elle existe
     *  - Retourne null si aucune entité n'est trouvée
     *
     * @param id identifiant de l'entité
     * @return l'entité trouvée ou null si absente
     */
	T findById(ID id);

	/**
     * Sauvegarde ou met à jour une entité dans le dépôt.
     *
     * Préconditions :
     *  - entity ne doit pas être null
     *
     * Postconditions :
     *  - L'entité est enregistrée dans le dépôt
     */

	void save(T entity);

	/**
     * Supprime l'entité associée à cet identifiant.
     *
     * Préconditions :
     *  - id ne doit pas être null
     *
     * Postconditions :
     *  - Si l'entité existe, elle est supprimée du dépôt
     *  - Si l'entité n'existe pas, aucune erreur ne doit être levée
     */
	void deleteById(ID id);
}


