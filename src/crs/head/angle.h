#ifndef CRS_ANGLE_H
#define CRS_ANGLE_H

#include "string"

class angle {

    private:
        float val;

    public:

        static float normalize(float angle);
        explicit angle(const float val_) : val(val_) {};
        angle operator + ( const angle& other) const;
        angle operator - ( const angle& other) const;
        angle operator * ( const angle& other) const;
        angle operator / ( const angle& other) const;
        float getValue() const;
        virtual ~angle() = default;

        [[nodiscard]] std::string toString() const;
};


#endif //CRS_ANGLE_H
