#ifndef CRS_ANGLE_H
#define CRS_ANGLE_H

#include <string>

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

        angle operator - ( const float& other) const;
        angle operator * ( const float& other) const;
        angle operator / ( const float& other) const;
        angle operator + ( const float& other) const;

        angle operator - ( const int& other) const;
        angle operator * ( const int& other) const;
        angle operator / ( const int& other) const;
        angle operator + ( const int& other) const;


        [[nodiscard]] float getDegrees() const;
        [[nodiscard]] float getRadians() const;
        virtual ~angle() = default;

        [[nodiscard]] static float deg2rad(float degress) ;
        [[nodiscard]] static float rad2deg(float radians) ;

        [[nodiscard]] std::string toString() const;
};


#endif //CRS_ANGLE_H
